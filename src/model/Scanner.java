package model;

public class Scanner implements IScan {

	@Override
	public void scanDocument(String content) {
		System.out.println("MP: Digitalizando documento: \n" + content);
	}
	
}
