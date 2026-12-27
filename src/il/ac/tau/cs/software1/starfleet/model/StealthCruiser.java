package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;
/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class StealthCruiser extends Fighter{
	private static int cloakingDevices = 0;
	static final int COST_OF_CLOACKINGDEVICE = 50;
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {		
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		StealthCruiser.cloakingDevices++;
	}

	// Creates a stealth cruiser with the standard weapons (see the assignment document)
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
		this(name, commissionYear, maximalSpeed, crewMembers, List.of(new Weapon("Laser Cannons", 10, 100)));
	}
	@Override
	public int getAnnualMaintenanceCost(){
		int annualMaintenanceCost = super.getAnnualMaintenanceCost();
		annualMaintenanceCost += COST_OF_CLOACKINGDEVICE * cloakingDevices;
		return annualMaintenanceCost;
	}
}
