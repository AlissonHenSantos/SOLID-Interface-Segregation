package view;

import model.Fax;
import model.IFax;
import model.IPrint;
import model.IScan;
import model.IXerox;
import model.MultiFunctionalPrinter;
import model.Scanner;

public class Main {
	
	public static void main(String[] args) {
		String content = "Conteúdo para operação de I/O";
		MultiFunctionalPrinter device = new MultiFunctionalPrinter();

		// Experimente os outros tipo de IODevice
		IFax fax = new Fax();
		IScan scan = new Scanner();
		//device = new StandardPrinter();
		fax(fax, content);
		fax(device, content);
		print(device,content);
		
		scann(scan, content);
		scann(device,content);
		
		xerox(device,content);
		
	}
	
	private static void fax(IFax device, String content) {
		device.faxDocument(content);
	}
	
	private static void print(IPrint device, String content) {
		device.printDocument(content);
	}
	
	private static void scann(IScan device, String content) {
		device.scanDocument(content);
	}
	
	private static void xerox(IXerox device, String content) {
		device.xeroxDocument(content);
	}
}
