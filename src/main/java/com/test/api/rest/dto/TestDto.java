package com.test.api.rest.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TestDto {
	private int size;
	private String unit;
	private String data;
	
	public TestDto(){
		size = 1;
		unit = "KB";
		data = "";
	}
}
