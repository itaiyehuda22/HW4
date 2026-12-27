package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship{
    private final String name;
    private final int commissionYear;
    private final float maximalSpeed;
    private final int firePower;
    private final Set<? extends CrewMember> crewMembers;
    private final int BaseAnnualMaintenanceCost;
    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, int firePower, Set<? extends CrewMember> crewMembers, int annualMaintenanceCost){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.firePower = firePower;
        this.crewMembers = crewMembers;
        this.BaseAnnualMaintenanceCost = annualMaintenanceCost;
        
    }

    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getCommissionYear() {
        return commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    @Override
    public int getFirePower() {
        return firePower;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return Set.copyOf(crewMembers);
    }

    @Override
    public int getAnnualMaintenanceCost(){
        return BaseAnnualMaintenanceCost;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (myAbstractSpaceship.class.isInstance(obj)){
            return name.equals(myAbstractSpaceship.class.cast(obj).getName());
        }
        return false;
    }

    @Override
    public String toString() {
        String simpleClass = this.getClass().getSimpleName();
        String toString = simpleClass +
        "\n\tName=" + getName() +
        "\n\tCommissionYear=" + getCommissionYear() +
        "\n\tMaximalSpeed=" + getMaximalSpeed() +
        "\n\tFirePower=" + getFirePower() +
        "\n\tCrewMembers=" + getCrewMembers().size() +
        "\n\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
        return toString;
    }

}

