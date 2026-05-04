import java.util.ArrayList;

public class Group extends Component{
    private String groupName;
    private String bossName ;
    private ArrayList<Component> children = new ArrayList<>();

    public Group( int level, String groupName, String bossName) {
        super(level);
        this.groupName = groupName;
        this.bossName = bossName;
    }
    public void add(Component c ){
        children.add(c);
    }
    public void remove(Component c ){
        children.remove(c);
    }

    public Group findGroup(String insertGroupName) {
        if (groupName.equals(insertGroupName))//at the toplevel compare to the input
            return this; //if yes return this to main,
        for (Component child : children) {// else go loop through The tomanagment child by loop through every elements of children using fun children.size
            if (child instanceof Group) {
                Group result = ((Group) child).findGroup(insertGroupName);
                if (result != null)
                    return result;
            }
        }
        throw new IllegalArgumentException("ERROR: Organization not found. Give it again.");
    }
    public boolean removePerson( String insertName) {
        for (int i = 0; i < children.size(); i++) {
            if (children.get(i) instanceof Person) {
                if (((Person) children.get(i)).getName().equals(insertName)){
                    children.remove(i);
                    return true;
                }
            }
            if (children.get(i) instanceof Group) {
                boolean result = ((Group) children.get(i)).removePerson(insertName);
                if (result){
                    return true;
                }
            }
        }
        throw new IllegalArgumentException("ERROR: Person not found. Give it again.");
    }

    @Override
    public void print() {
        System.out.println();
        String space = "";
        for (int i = 0; i < level * 2; i++) {
            space = space + " ";
        }
        System.out.println(  space + "Group: " + groupName + ", boss's name: " + bossName);
        for (Component child : children) {
            child.print();
        }
    }

}
