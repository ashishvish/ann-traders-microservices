package com.example.demo.service;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Base64;

import org.springframework.stereotype.Service;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

@Service
public class AWSservice {

	String accessKey = ""; //removed due to git push violation
	String secretKey = ""; //removed due to git push violation

	static Region region = Region.US_WEST_1;

	
	
	public String putImageIntoBucket(String fileName, String imageData) {
		String bucketName="ann-trader-bucket-ashish";
		String file_name= "";
		try {
			String [] value= imageData.split(",");
			file_name= fileName.concat(".").concat(value[0].replaceAll("data:image/", "").replaceAll(";base64", ""));
//			int separatorIndex = imageData.indexOf(",");
			String encodedString = value[1];
			
			byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
			InputStream inputStream = new ByteArrayInputStream(decodedBytes);
			S3Client s3 = S3Client.builder().region(region).build();
			PutObjectRequest putObjectRequest = PutObjectRequest.builder()
	                .bucket(bucketName)
	                .key(file_name) 
	                .build();
	            // Upload the file
			PutObjectResponse resp=  s3.putObject(putObjectRequest, RequestBody.fromInputStream(inputStream, decodedBytes.length));
	            System.out.println("Image '" + fileName + "' uploaded successfully to S3 bucket '" + resp.toString() + "'.");
		}catch(Exception e) {
			e.printStackTrace();
		}
		return file_name;
	}
}
