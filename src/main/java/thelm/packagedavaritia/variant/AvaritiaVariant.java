package thelm.packagedavaritia.variant;

public enum AvaritiaVariant {

	RE("Re:Avaritia", "PackagedAvaritia:Re", "committee.nova.mods.avaritia.Avaritia"),
	;

	public final String avaritiaVariant;
	public final String modVariant;
	public final String mainClass;

	AvaritiaVariant(String avaritiaVariant, String modVariant, String mainClass) {
		this.avaritiaVariant = avaritiaVariant;
		this.modVariant = modVariant;
		this.mainClass = mainClass;
	}
}
