package Empresa;

public class Departamento {

	private int numDep;
	private String nombreDep ;
	private String loc ;
	
	
	public Departamento() {
	}
	 
	public Departamento(int numDep, String nombreDep, String loc) {
		this.numDep = numDep;
		this.nombreDep = nombreDep;
		this.loc = loc;
	}

	
	public int getNumDep() {
		return numDep;
	}

	public void setNumDep(int numDep) {
		this.numDep = numDep;
	}

	public String getNombreDep() {
		return nombreDep;
	}

	public void setNombreDep(String nombreDep) {
		this.nombreDep = nombreDep;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

	@Override
	public String toString() {
		return "departamento [numDep=" + numDep + ", nombreDep=" + nombreDep + ", loc=" + loc + "]";
	}
	
	
	
	
	
}
