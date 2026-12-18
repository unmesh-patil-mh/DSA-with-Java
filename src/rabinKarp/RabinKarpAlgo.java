package rabinKarp;

public class RabinKarpAlgo {
	// Taking one prime Number to calculate the Hash
	private static int PRIME = 101;
	
	// Hashing Function to Calculate the hash value of the String
	private double Hashing(String str) {
		double hash = 0;
		
		for(int i = 0 ; i < str.length() ; i++) {
			hash = hash + str.charAt(i) * Math.pow(PRIME, i);
		}
		
		return hash;
	}
	
	// Rolling Hash
	/*
	 * Rolling Hash - Used to calculate hash by replacing one char and adding new char
	 * - Here if Hash of Unmes is 201
	 * - using rolling Hash if we want to calculate hash of nmesh we will just remove the
	 * U and hash the h and add it instead of calculating hash of nmes again
	 * - Help to improve optimization of our code 
	 * */
	
	// Rolling hash is used below
	private double updateHash(double oldHash,char OldChar,char newChar,int length) {
		// Removing the Old char from hash
		double newHash = (oldHash - OldChar)/PRIME;
		
		// Adding new Char into Hash
		newHash = newHash + newChar*Math.pow(PRIME,length-1);
		
		return newHash;
	}
	
	// Rabin-Karp Algorithm code final
	public void search(String text, String pattern) {
		int patternLength = pattern.length();
		double patternHash = Hashing(pattern);
		double textHash = Hashing(text.substring(0, patternLength));
		
		// Now Searching for same hash value one by one in the loop
		for(int i = 0 ; i <= text.length() - patternLength; i++) {
			// if same hash code 
			if(textHash == patternHash) {
				// Compare the characters in the String
				if(text.substring(i, i + patternLength).equals(pattern)) {
					System.out.println("Pattern Found at Index " + i + " - " + (i + patternLength - 1));
				}
			}
			// Update the Hash after each has code checking using rolling hash
			if(i < text.length() - patternLength) {
				textHash = updateHash(textHash,text.charAt(i),text.charAt(i+patternLength),patternLength);
			}
		}
	}
}
