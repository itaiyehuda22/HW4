package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.List;

public abstract class myAbstractBattleship extends myAbstractSpaceship{
    private final List<Weapon> weapons;
    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons, int BaseAnnualMaintenanceCost){

        super(name, commissionYear, maximalSpeed, myAbstractBattleship.calcFirePower(weapons), crewMembers, BaseAnnualMaintenanceCost);
        this.weapons = weapons;
    }

    public static int calcFirePower(List<Weapon> weapons){
        int weaponsFirePower = 10;
        for (Weapon weapon: weapons){
            weaponsFirePower += weapon.getFirePower();
        }
        return weaponsFirePower;
    }

    public static int calculateWeaponsCost(List<Weapon> weapons){
        int weaponCost = 0;
        for (Weapon weapon: weapons){
            weaponCost += weapon.getAnnualMaintenanceCost();
        }
        return weaponCost;
    }

    public List<Weapon> getWeapon(){
        return List.copyOf(weapons);
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return super.getAnnualMaintenanceCost() + calculateWeaponsCost(weapons);
    }

    @Override
    public String toString(){
        
        return super.toString() + "\n\tWeaponArray=" + getWeapon();
    }

    

}
