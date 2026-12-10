package cel10dic;
import java.util.Scanner;
//import java.util.ArrayList;
public class Cellulare 
{
	private double creditoDisponibile;
	private int chiamateEffettuate;
	private double tariffa;
	
	public void avvio()
	{
		Scanner input = new Scanner(System.in);
		boolean tornaAlMenu = true;
		while (tornaAlMenu)
		{

			System.out.println("Benvenuto! Inserisci il numero corrispondente all'azione che vuoi eseguire: ");
			System.out.println("1. Ricarica");
			System.out.println("2. Imposta tariffa");
			System.out.println("3. Chiama");
			System.out.println("4. Credito");
			System.out.println("5. Contatore chiamate");
			System.out.println("6. Azzera chiamate");
			System.out.println("7. Spegni");			

			int opzione = input.nextInt();
			
			switch(opzione)
			{
			case 1:
				ricarica(input);
				break;								
			case 2:
				impostaTariffa(input);
				break;
			case 3:
				chiama(input);
				break;
			case 4:
				System.out.println("Il tuo credito corrente è di: " + creditoDisponibile + "€.");
				break;
			case 5:
				System.out.println("Al momento ci sono registrate: " + chiamateEffettuate + " chiamate.");
				break;
			case 6:
				chiamateEffettuate = 0;
				System.out.println("Registro chiamate azzerato con successo! Al momento ci sono registrate: " + chiamateEffettuate + " chiamate.");
				break;
			case 7:
				System.out.println("Grazie per aver utilizzato il sistema. Alla prossima!");
				tornaAlMenu = false;
				break;
				default:
					System.out.println("Si prega di premere uno dei tasti indicati!");
					break;
			}
		}
		input.close();  
	}
	
	
	
	
	public void ricarica(Scanner input)
	{
		boolean riprova = true;
		
		while (riprova)
		{
		System.out.println("Credito disponibile: " + creditoDisponibile + " euro.");
		System.out.println("Inserire il credito da ricaricare tra i seguenti: 5€, 10€, 25€");
		int importo = input.nextInt();
				
			switch(importo)
			{
			case 5:
				creditoDisponibile = (creditoDisponibile + 5);
				System.out.println("Ricarica effettuata con successo. Nuovo credito disponibile: " + creditoDisponibile + " euro.");
				System.out.println("Premere 8 per eseguire una nuova ricarica; altrimenti, premere 9 per tornare al menu principale");
				int alternato = input.nextInt();
					switch(alternato) 
					{
					case 8:
						riprova = true;
						break;
					case 9:
						riprova = false;
						break;
					default:
						System.out.println("Valore inserito non valido. Ritorno automatico al menu principale!");
						System.out.println("");
						riprova = false;
						break;
					}
				break;
			case 10:
				creditoDisponibile = (creditoDisponibile + 10);
				System.out.println("Ricarica effettuata con successo. Nuovo credito disponibile: " + creditoDisponibile + " euro.");
				System.out.println("Premere 8 per eseguire una nuova ricarica; altrimenti, premere 9 per tornare al menu principale");
				int alternato1 = input.nextInt();
					switch(alternato1) 
					{
					case 8:
						riprova = true;
						break;
					case 9:
						riprova = false;
						break;
					default:
						System.out.println("Valore inserito non valido. Ritorno automatico al menu principale!");
						System.out.println("");
						riprova = false;
						break;
					}
				break;
			case 25:
				creditoDisponibile = (creditoDisponibile + 25);
				System.out.println("Ricarica effettuata con successo. Nuovo credito disponibile: " + creditoDisponibile + " euro.");
				System.out.println("Premere 8 per eseguire una nuova ricarica; altrimenti, premere 9 per tornare al menu principale");
				int alternato2 = input.nextInt();
					switch(alternato2) 
					{
					case 8:
						riprova = true;
						break;
					case 9:
						riprova = false;
						break;
					default:
						System.out.println("Valore inserito non valido. Ritorno automatico al menu principale!");
						System.out.println("");
						riprova = false;
						break;
					}
				break;
				default:
					System.out.println("Importo inserito non valido, si prega di inserire uno dei valori indicati!");
					System.out.println("");
					riprova = true;
					break;
			}
			}
	}
	
	
	
	public void impostaTariffa(Scanner input)
	{
		boolean riprova1 = true;
		
		while(riprova1)
		{
			System.out.println("Lettura della SIM in corso: impostare tariffa (in valori interi) comunicata dal vostro gestore telefonico!");
			int tariffaInserita = input.nextInt();
			tariffa = tariffaInserita/100.0;
			System.out.println("Tariffa correttamente impostata a " + tariffa + " €/minuto!");
			System.out.println("In caso di errore, premere 8 per reimpostare la tariffa; altrimenti, premere 9 per tornare al menu principale!");
			
			int alternato3 = input.nextInt();
				switch(alternato3)
				{
				case 8:
					riprova1 = true;
					break;
				case 9:
					riprova1 = false;
					break;
				default:
					System.out.println("Valore inserito non valido. Ritorno automatico al menu principale!");
					System.out.println("");
					riprova1 = false;
					break;
				}
		}
	}
	
	
	
	
	public void chiama(Scanner input)
	{
		
		boolean riprova2 = true;
		
		while (riprova2)
		{
			if (tariffa <= 0)
			{
				System.out.println("Impossibile eseguire l'operazione: tariffa non impostata");
				riprova2 = false;
			} else if (creditoDisponibile <= 0)
			{
				System.out.println("Impossibile eseguire l'operazione: credito non disponibile");
				riprova2 = false;
			} else 
			{
				input.nextLine(); // lo metto qui altrimenti a condizione errata mi ripropone l'inserimento del numero ma con necessità di doppio invio perchè calcola /n
				System.out.println("Inserire il numero da voler chiamare:");
				String numeroDaChiamare = input.nextLine();
				if (numeroDaChiamare.length() < 6 || numeroDaChiamare.length() > 15)
				{
					System.out.println("Numero inserito non valido, riprova!");
				} else
				{
					System.out.println("Inserire i minuti di chiamata desiderati!");
					int durataChiamata = input.nextInt();
					double minutiPerTariffa = tariffa*durataChiamata;
					
					if (durataChiamata <= 0)
					{
						System.out.println("Durata non valida: inserisci almeno 1 minuto.");
					    riprova2 = false;
					}else if (creditoDisponibile >= minutiPerTariffa)
					{
						chiamateEffettuate++;
						creditoDisponibile = creditoDisponibile - minutiPerTariffa;
						System.out.println("Chiamata avvenuta con successo! Credito disponibile aggiornato: " + creditoDisponibile + "€.");
						riprova2 = false;
					} else
					{
						chiamateEffettuate++;
						creditoDisponibile = 0.0;
						System.out.println("Chiamata interrotta improvvisamente: credito non sufficiente! Credito disponibile aggiornato: " + creditoDisponibile + "€.");
						riprova2 = false;
					}
				}
				
			}
		}
	}
}
