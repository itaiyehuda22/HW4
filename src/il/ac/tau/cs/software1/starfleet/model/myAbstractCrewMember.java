package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember{
    private final int age;
    private final int yearsInService;
    private final String name;

    public myAbstractCrewMember(int age, int yearsInService, String name){
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

    @Override
    public int getAge(){
        return age;
    }

    @Override
    public int getYearsInService(){
        return yearsInService;
    }

    @Override
    public String getName(){
        return name;
    }
    
    @Override
    public boolean equals(Object obj){
        if (CrewMember.class.isInstance(obj)){
            return this.getName().equals(CrewMember.class.cast(obj).getName());
        } else {return false;}
    }
    @Override
    public int hashCode() {
        return this.getName().hashCode();
    }
}
