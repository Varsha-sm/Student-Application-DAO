package in.pentagon.studentapp.dto;

public class Student {
	
	//columns or attribute/instance variables 
	
	private int ID;
	private String NAME;
	private long PHONE;
	private String MAIL;
	private String BRANCH;
	private String LOC;
	private String PASSWORD;
	private String DATE;
	
	
	//getters and setters
	
	
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public String getNAME() {
		return NAME;
	}
	public void setNAME(String nAME) {
		NAME = nAME;
	}
	public long getPHONE() {
		return PHONE;
	}
	public void setPHONE(long pHONE) {
		PHONE = pHONE;
	}
	public String getMAIL() {
		return MAIL;
	}
	public void setMAIL(String mAIL) {
		MAIL = mAIL;
	}
	public String getBRANCH() {
		return BRANCH;
	}
	public void setBRANCH(String bRANCH) {
		BRANCH = bRANCH;
	}
	public String getLOC() {
		return LOC;
	}
	public void setLOC(String lOC) {
		LOC = lOC;
	}
	public String getPASSWORD() {
		return PASSWORD;
	}
	public void setPASSWORD(String pASSWORD) {
		PASSWORD = pASSWORD;
	}
	public String getDATE() {
		return DATE;
	}
	public void setDATE(String dATE) {
		DATE = dATE;
	}
	@Override
	public String toString() {
		return "Student [ID=" + ID + ", NAME=" + NAME + ", PHONE=" + PHONE + ", MAIL=" + MAIL + ", BRANCH=" + BRANCH
				+ ", LOC=" + LOC + ", DATE=" + DATE + "]";
	}
	
	
}
