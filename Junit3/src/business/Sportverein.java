package business;

import java.util.ArrayList;

public class Sportverein {
	
    private String name;
    private String ort;
	private int anzahlMitglieder;
    private int anzahlEhemaligerMitglieder;
    private ArrayList<String> sportarten=new ArrayList<>();
   // private String[] sportarten;
    
    public Sportverein(String name, String ort, int anzahlMitglieder,
       	int anzahlEhemaligerMitglieder, String[] sportarten){
    	/*if(sportarten == null) {
    		throw new IllegalArgumentException();
    	}*/
    	this.name = name;
      	this.ort = ort;
       	this.anzahlMitglieder = anzahlMitglieder;
       	this.anzahlEhemaligerMitglieder = anzahlEhemaligerMitglieder;
    //   	this.sportarten = sportarten;
       	setSportartenAusStringArray(sportarten);
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOrt() {
		return ort;
	}

	public void setOrt(String ort) {
		this.ort = ort;
	}

	public int getAnzahlMitglieder() {
		return anzahlMitglieder;
	}

	public void setAnzahlMitglieder(int anzahlMitglieder) {
		this.anzahlMitglieder = anzahlMitglieder;
	}

	public int getAnzahlEhemaligerMitglieder() {
		return anzahlEhemaligerMitglieder;
	}

	public void setAnzahlEhemaligerMitglieder(int anzahlEhemaligerMitglieder) {
		this.anzahlEhemaligerMitglieder = anzahlEhemaligerMitglieder;
	}

	 public ArrayList<String> getSportarten() {
			return sportarten;
		}

		public void setSportarten(String [] sportarten) {
			//this.sportarten = sportarten;
			setSportartenAusStringArray(sportarten);
		}
		
		
		private void setSportartenAusStringArray(String [] sportarten) {
			this.sportarten=new ArrayList<String>();
			for(int i=0; i<sportarten.length;i++) {
				this.sportarten.add(sportarten[i]);
			}	
		}

 	

	public String getSportartenAlsString(char trenner) {
		String ergebnis = "";
		int i = 0;
		for(i = 0; i < this.getSportarten().size() - 1; i++) {
			ergebnis = ergebnis + this.getSportarten().get(i) + trenner; 
		}
		return ergebnis	+ this.getSportarten().get(i);
	}
	
	public String gibSportvereinZurueck(char trenner){
  		return this.getName() + trenner 
  			+ this.getOrt() + trenner
  			+ this.getAnzahlMitglieder() + trenner
  		    + this.getAnzahlEhemaligerMitglieder() + trenner + "\n"
  		    + this.getSportartenAlsString(trenner) + "\n";
  	}
	
}




