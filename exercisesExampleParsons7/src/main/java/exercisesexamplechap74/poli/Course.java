package exercisesexamplechap74.poli;

public class Course {
	// an array of modules
	private String name;
	private Module[] modules = new Module[20];
	private int moduleCount = 0;
	
	public Course(String name, int i, int j) {
        this.name = name;
    }
	//some previously introduced code omitted here…
	// 'addModule' adds a parameter module to the array.
	public void addModule(Module new_module)
	{
	if(moduleCount < modules.length)
	{
	modules[moduleCount] = new_module;
	moduleCount++;
	}
	else
	{
	System.out.println("Cannot add more modules");
	}
	}
	public int getTotalCredits()
	{
	int total = 0;
	for (int i = 0; i < getModuleCount(); i++) {
	total += getModules()[i].getCreditPoints();
	}
	return total;
	}
	public Module[] getModules() {
	return modules;
	}
	public int getModuleCount() {
	return moduleCount;

	}
	public String getName() {
		return name;
	}
}
