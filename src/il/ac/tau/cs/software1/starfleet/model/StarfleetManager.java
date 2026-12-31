package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Comparator;

public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> sortedFleet = new ArrayList<>(fleet);
		Comparator<Spaceship> comparator = new Comparator<>(){
			@Override
			public int compare(Spaceship ship1, Spaceship ship2){
				int compareFirePower = Integer.compare(ship2.getFirePower(), ship1.getFirePower());
				if(compareFirePower != 0){
					return compareFirePower;
				}

				int compareCommissionYear = Integer.compare(ship2.getCommissionYear(), ship1.getCommissionYear());
				if (compareCommissionYear != 0){
					return compareCommissionYear;
				}

				return ship1.getName().compareTo(ship2.getName());
				
			}
		};
		Collections.sort(sortedFleet, comparator);
		List<String> sortedFleetStrings = sortedFleet.stream().map(Spaceship::toString).collect(Collectors.toList());
		return sortedFleetStrings;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> instanceNumberPerClass = new HashMap<>();
		for (Spaceship ship: fleet){
			String shipClass = ship.getClass().getSimpleName();
			int instances = instanceNumberPerClass.getOrDefault(shipClass, 0) + 1;
			instanceNumberPerClass.put(shipClass, instances);
		}
		return instanceNumberPerClass;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int totalMaintenanceCost = fleet.stream().mapToInt(ship -> ship.getAnnualMaintenanceCost()).sum();
		return totalMaintenanceCost;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> fleetWeaponNames = new HashSet<String>();
		for(Spaceship ship: fleet){
			if (myAbstractBattleship.class.isInstance(ship)){
				for(Weapon weapon: myAbstractBattleship.class.cast(ship).getWeapon()){
					fleetWeaponNames.add(weapon.getName());
				}
			}
		}
		return fleetWeaponNames;

	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float)sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> highestRankingOfficerPerShip = new HashMap<>();
		for (Spaceship ship: fleet){
			Officer highestOfficer = null;
			for(CrewMember crewMember: ship.getCrewMembers()){
				if (Officer.class.isInstance(crewMember)){
					Officer officer = Officer.class.cast(crewMember);
					if(highestOfficer == null || highestOfficer.getRank().compareTo(officer.getRank()) < 0){
						highestOfficer = officer;
					}
				}
			}
			if (highestOfficer != null){
				highestRankingOfficerPerShip.put(highestOfficer, ship);
			}
		}
		return highestRankingOfficerPerShip;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> ranksPopularityMap = new HashMap<>();
		for (Spaceship ship: fleet){
			Set<? extends CrewMember> crew = ship.getCrewMembers();
			for(CrewMember member: crew){
				if(Officer.class.isInstance(member)){
					OfficerRank rank = Officer.class.cast(member).getRank();
					int popularity = ranksPopularityMap.getOrDefault(rank, 0) + 1;
					ranksPopularityMap.put(rank, popularity);
				}
			}
		};

		return ranksPopularityMap.entrySet().stream().sorted((entry1, entry2) -> 
		{int comparePopularity = Integer.compare(entry1.getValue(), entry2.getValue());
			if (comparePopularity != 0) {
				return comparePopularity;
			}
			else{
			return entry1.getKey().compareTo(entry2.getKey());
			}
		}).collect(Collectors.toList());
	}
}
