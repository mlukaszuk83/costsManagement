package com.jml.cm.model.authentication;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;

import com.jml.cm.exception.IncorrectLoginException;

public class PasswordDecoder {
	
	private PasswordDecoder() {}

	public static void validate(String userPassword, Password dbPassword) throws NoSuchAlgorithmException, InvalidKeySpecException, IncorrectLoginException {
		
		Password validatedPassword = PasswordEncoder.processPassword(userPassword, dbPassword.getSalt());
		validate(validatedPassword.getPassword(), dbPassword.getPassword());
	}
	
	private static void validate(byte[] validatedPassword, byte[] dbPassword) throws IncorrectLoginException {
		
		int diff = validatedPassword.length ^ dbPassword.length;
        for(int i = 0; i < validatedPassword.length && i < dbPassword.length; i++)
        {
            diff |= validatedPassword[i] ^ dbPassword[i];
            if (diff != 0)
            {
            	break;
            }
        }
        
        if (diff != 0)
        {
        	throw new IncorrectLoginException();
        }
	}
}
