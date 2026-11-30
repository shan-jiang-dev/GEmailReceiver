package com.example.GEmailReceiver.Entity;

import java.util.Date;

import lombok.Data;

@Data
public class Email {

	private String from;
	private String subject;
	private Date receivedDate;
	private String content;
}
