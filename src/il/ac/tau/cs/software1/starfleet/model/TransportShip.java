package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends myAbstractSpaceship {
	private final int cargoCapacity;
	private final int passengerCapacity;
	private static final int BASECOST = 3000;
	private static final int COST_PER_PASSENGER = 3;
	private static final int COST_PER_CARGO = 5;


	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, 10, crewMembers, BASECOST);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return passengerCapacity;
	}
	@Override
	public int getAnnualMaintenanceCost(){
		return super.getAnnualMaintenanceCost() + (COST_PER_PASSENGER * passengerCapacity) + (COST_PER_CARGO * cargoCapacity);
	}
	@Override
	public String toString() {
		String TransportString = "\n\tCargoCapacity=" + getCargoCapacity() + "\n\tPassengerCapacity=" + getPassengerCapacity();
		return super.toString() + TransportString;
	}
}
