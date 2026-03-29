package com.test.api.rest;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.api.rest.dto.TestDto;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class ApiController {
	
	private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	
	@GetMapping("/now")
	public ResponseEntity<Map<String, String>> getNow(){
		
		log.info("/now");
		
		Map<String, String> resultMap = new HashMap<>();
		LocalDateTime datetime = LocalDateTime.now();
		String now = datetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
		resultMap.put("date", now);
		
		try {
			InetAddress host = InetAddress.getLocalHost();
			resultMap.put("hostname", host.getHostName());
		} catch (UnknownHostException e) {
			resultMap.put("hostname", "unknownHost");
		}
		return ResponseEntity.ok(resultMap);
	}
	
	@PostMapping("/test/size")
	public ResponseEntity<String> testSize(TestDto param){
		if(param == null) param = new TestDto();
		int size = param.getSize() < 1 ? 1 : param.getSize();
		String unit = param.getUnit().toUpperCase();
		int dataSize = StringUtils.hasText(param.getData()) ? param.getData().length() : 0;
		
		log.info("/test/size ::: size: {}, unit: {}, data.length: {}", size, unit, dataSize);
		
		long targetBytes = unit.equals("MB") ? (long) size * 1024 * 1024 : (long) size * 1024;
		
		return ResponseEntity.ok(generateData(targetBytes));
	}
	
	private String generateData(long length) {
		Random random = new Random();
        StringBuilder sb = new StringBuilder();
        
        for(long i=0; i<length; i++) {
        	sb.append(CHARS.charAt(random.nextInt(CHARS.length())));
        }
        
        return sb.toString();
	}
}
