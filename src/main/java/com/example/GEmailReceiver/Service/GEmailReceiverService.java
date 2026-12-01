package com.example.GEmailReceiver.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.GEmailReceiver.Entity.Email;

import jakarta.annotation.PostConstruct;
import jakarta.mail.BodyPart;
import jakarta.mail.Folder;
import jakarta.mail.Message;
import jakarta.mail.Session;
import jakarta.mail.Store;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMultipart;

@Service
public class GEmailReceiverService {

	private List<Email> allEmailsList = new ArrayList<>();
	private int lastMessageCount = -1;
	private boolean initialFetch = false;

	@Value("${spring.mail.password}")
	private String password;

	@Value("${spring.mail.username}")
	private String username;
	/*
	 * @PostConstruct 是 Java 的一个生命周期注解 A method marked with @PostConstruct runs
	 * automatically, one time, right after Spring creates the object and finishes
	 * injecting its dependencies. You don't need to call it yourself. Spring calls
	 * it for you. Spring 创建一个 Bean 的大致顺序是： 1. 调用构造方法，创建对象 2. 注入依赖（@Autowired
	 * 的字段、setter 等） 3. 执行 @PostConstruct 方法 ← 这里 4. Bean 进入可用状态 5.
	 * 容器关闭时，执行 @PreDestroy 方法
	 */

	@PostConstruct
	public void initialMails() {
		fetchAllMails();
		initialFetch = true;
	}

	@Scheduled(fixedRate = 10000) // 10 seconds = 10000 ms
	public void newlyReceivedMails() {
		if (!initialFetch) {
			initialMails();
			return;
		}

		try {

			Properties props = new Properties();
			props.put("mail.store.protocol", "imap");
			props.put("mail.imap.host", "imap.gmail.com");
			props.put("mail.imap.port", "993");
			props.put("mail.imap.ssl.enable", "true");

			// Create the session
			Session session = Session.getInstance(props);
			Store store = session.getStore("imap");

			store.connect("imap.gmail.com", username, password);

			Folder inboxFolder = store.getFolder("INBOX"); // [Gmail]/Sent Mail
			inboxFolder.open(Folder.READ_ONLY);

			int currentMailsCount = inboxFolder.getMessageCount();

			if (currentMailsCount > lastMessageCount) {

				// fetch the new emails, and append new emails on to the top of the stack emails
				Message[] newMessages = inboxFolder.getMessages(lastMessageCount + 1, currentMailsCount);
				System.out.println("You Got a new Email! " + newMessages.length);

				for (Message message : newMessages) {

					Email email = new Email();
					email.setFrom(InternetAddress.toString(message.getFrom()));
					email.setSubject(message.getSubject());
					email.setReceivedDate(message.getReceivedDate());
					email.setContent(getTextFromMessage(message));

					allEmailsList.add(0, email); // add new email to top of the list.
				}

				lastMessageCount = currentMailsCount;
			} else {
				System.out.println("No New Mails Found");
			}

			inboxFolder.close(false);
			store.close();
		} catch (Exception e) {
			System.out.println("Error in fetching newly received mails " + e.getMessage());
		}
	}

	// fetch all the mails so that users don't need to wait
	private void fetchAllMails() {
		try {
			/** 1. Connect to the Gmail account. **/
			// Create a Properties object to store email settings.
			Properties props = new Properties();

			props.put("mail.store.protocol", "imap"); // IMAP = Internet Message Access Protocol
			props.put("mail.imap.host", "imap.gmail.com"); // Set Gmail's IMAP server address. Send email: SMTP，read
															// email: IMAP
			props.put("mail.imap.port", "993"); // Set the IMAP server port to 993.
			props.put("mail.imap.ssl.enable", "true"); // Enable SSL encryption for a secure connection.

			// Create the session
			Session session = Session.getInstance(props);
			Store store = session.getStore("imap");
			store.connect("imap.gmail.com", username, password);

			/** 2. Read email from the Inbox. **/
			Folder inboxFolder = store.getFolder("INBOX"); // Sent
			inboxFolder.open(Folder.READ_ONLY);

			// get all the folder full name
//			Folder[] folders = store.getDefaultFolder().list("*");
//			for (Folder folder : folders) {
//				System.out.println(folder.getFullName());
//			}
			// [Gmail], [Gmail]/All Mail, [Gmail]/Drafts, [Gmail]/Important, [Gmail]/Sent
			// Mail, [Gmail]/Spam, [Gmail]/Starred, [Gmail]/Trash

			Message[] allMails = inboxFolder.getMessages(); // each message is an email
			System.out.println("Initail Fetch total mails count " + allMails.length);

			/** 3. Convert email information into Email Java object. **/
			for (Message message : allMails) {

				Email email = new Email();
				email.setFrom(InternetAddress.toString(message.getFrom()));
				email.setSubject(message.getSubject());
				email.setReceivedDate(message.getReceivedDate());
				email.setContent(getTextFromMessage(message));
				System.out.println(message.getSubject());
				allEmailsList.add(email); // Save the email to allEmailsList.
			}

			lastMessageCount = inboxFolder.getMessageCount();
			System.out.println("Last Message Count " + lastMessageCount);

			inboxFolder.close(false);
			store.close();

		} catch (Exception e) {
			System.out.println("Error in fetching initial Mails " + e.getMessage());
		}
	}

	public String getTextFromMessage(Message message) throws Exception {

		if (message.isMimeType("text/plain")) {

			return message.getContent().toString();

		} else if (message.isMimeType("multipart/*")) { // contains attachment
			MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
			return getTextFromMimeMultipart(mimeMultipart);
		}

		return "";
	}

	public String getTextFromMimeMultipart(MimeMultipart mimeMultipart) throws Exception {

		StringBuilder builder = new StringBuilder();

		for (int i = 0; i < mimeMultipart.getCount(); i++) {
			BodyPart bodyPart = mimeMultipart.getBodyPart(i);

			if (bodyPart.isMimeType("text/plain")) {
				builder.append(bodyPart.getContent());
			}
		}

		return builder.toString();
	}

	public List<Email> getSentEmails() {

		List<Email> sentEmailsList = new ArrayList<>();

		try {
			Properties props = new Properties();

			props.put("mail.store.protocol", "imap");
			props.put("mail.imap.host", "imap.gmail.com");
			props.put("mail.imap.port", "993");
			props.put("mail.imap.ssl.enable", "true");

			// Create a Session
			Session session = Session.getInstance(props);

			// Connect to Gmail
			Store store = session.getStore("imap");
			store.connect("imap.gmail.com", username, password);

			// Open the Sent folder
			Folder sentFolder = store.getFolder("[Gmail]/Sent Mail");
			sentFolder.open(Folder.READ_ONLY);

			// Retrieve all sent messages
			Message[] messages = sentFolder.getMessages();

			for (Message message : messages) {

				Email email = new Email();

				email.setFrom(InternetAddress.toString(message.getFrom()));

				email.setTo(InternetAddress.toString(message.getRecipients(Message.RecipientType.TO)));

				email.setSubject(message.getSubject());

				email.setSentDate(message.getSentDate());

				email.setContent(getTextFromMessage(message));

				sentEmailsList.add(email);
			}

			// Close the connection
			sentFolder.close(false);
			store.close();

		} catch (Exception e) {
			System.out.println("Error fetching sent emails: " + e.getMessage());
		}

		// Sort by sent date, newest first
		sentEmailsList.sort(Comparator.comparing(Email::getSentDate, Comparator.nullsLast(Comparator.reverseOrder())));

		return sentEmailsList;
	}

	public List<Email> getEmails() {

		allEmailsList
				.sort(Comparator.comparing(Email::getReceivedDate, Comparator.nullsLast(Comparator.reverseOrder())));
		return allEmailsList;

	}

}
