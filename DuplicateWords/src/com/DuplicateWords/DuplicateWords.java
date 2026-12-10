package com.DuplicateWords;

public class DuplicateWords {
	
	public static void main(String[] args) {
		
		String str = "Java is easy Java is powerful Java is important";
		
		String words[] = str.split(" ");
		
		for(int i = 0; i < words.length; i++) {
			int count = 1;
			
			if(words[i].equals(" ")) {
				continue;
			}
			
		for(int j = i + 1; j < words.length; j++) {
			
			if(words[i].equals(words[j])) {
				count++;
				words[j] = " ";
			}
		}
		
		if(count > 1) {
			System.out.println(words[i] + " appears" + " "+ count + " times");
		}
		
		}
		
	}

}
