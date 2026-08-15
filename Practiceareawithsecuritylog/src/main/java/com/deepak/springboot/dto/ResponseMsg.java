package com.deepak.springboot.dto;

public class ResponseMsg {
	String msg;
	String token;
	
	public ResponseMsg() {
		
	}
	public String getMsg() {
		return msg;
	}
 
	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	public ResponseMsg(String msg) {
		super();
		this.msg = msg;
	}
	public ResponseMsg(String msg, String token) {
		super();
		this.msg = msg;
		this.token = token;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
}