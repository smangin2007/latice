package latice.model;

public class Player {

	private final String name;
	private final Pool pool;
	private final Rack rack;
	private Integer nbPoints;
	
	public Player(String name, Pool pool, Rack rack, Integer nbPoints) {
		this.name = name;
		this.pool = pool;
		this.rack = rack;
		this.nbPoints = nbPoints;
	}
	

	public Player(String name, Pool pool, Rack rack) {
		this(name,pool,rack,0);
	}
	
	public Player(String name, Pool pool) {
		this(name,pool,new Rack(),0);
	}

	public void initRack() {
		rack.initTiles(pool);
	}

	public Integer getNbPoints() {
		return nbPoints;
	}

	public String getName() {
		return name;
	}


	public Pool getPool() {
		return pool;
	}


	public Rack getRack() {
		return rack;
	}
	
	public void setNbPoints(Integer nbPoints) {
		this.nbPoints = nbPoints;
	}
}
