package Java;

public class Pojo {
	 private int id;
	    private String name;

   public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	public static void main(String[] args) {
		Pojo oj=new Pojo();
		oj.setId(11);
		oj.setName("Saniya");
		System.out.println("ID : "+oj.getId());
		System.out.println("Name : "+oj.getName());
		
	}
}


