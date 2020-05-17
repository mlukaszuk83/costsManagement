package com.jml.cm.model.authentication;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import org.springframework.stereotype.Component;

@Component
public class PasswordEncoder {
	
	private static final int KEY_LENGTH = 256;
	private static final int ITERATIONS = 1000;
	
	
	public Password processPassword(String password) throws NoSuchAlgorithmException, InvalidKeySpecException {
		return processPassword(password, getSalt());
	}

	public static Password processPassword(String password, byte[] salt) throws NoSuchAlgorithmException, InvalidKeySpecException {
				
		PBEKeySpec spec = new  PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
		SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
        byte[] hashedPassword = skf.generateSecret(spec).getEncoded();
        
		return new Password(hashedPassword, salt);
	}
	
	private static byte[] getSalt() throws NoSuchAlgorithmException {
		
		SecureRandom sr = SecureRandom.getInstance("SHA1PRNG");
        byte[] salt = new byte[KEY_LENGTH];
        sr.nextBytes(salt);
        
        return salt;
	}
}
