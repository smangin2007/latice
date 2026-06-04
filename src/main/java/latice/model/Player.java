package latice.model;

import latice.model.tile.Tile;
import latice.util.EmptyPoolException;

public class Player {

	private final String name;
	private final Pool pool;
	private final Rack rack;
	private Integer nbPoints;
	private Integer nbPlayedTiles;
	
	public Player(String name, Pool pool, Rack rack, Integer nbPoints,Integer nbPlayedTiles) {
		this.name = name;
		this.pool = pool;
		this.rack = rack;
		this.nbPoints = nbPoints;
		this.nbPlayedTiles = nbPlayedTiles;
	}
	

	public Player(String name, Pool pool, Rack rack) {
		this(name,pool,rack,0,0);
	}
	
	public Player(String name, Pool pool) {
		this(name,pool,new Rack(),0,0);
	}

	public void initRack() {
		drawUntillRackIsFull();
	}
	
	public boolean draw() {
		if (this.rack.getSize() < Constants.NB_MAX_TILES_RACK) {
			try {
				rack.addTile(pool.drawTile());
				return true;
			} catch (EmptyPoolException e){
				return false;
			}
			
		} 
		return false;
	}
	
	public void drawUntillRackIsFull() {
		boolean succesfulDraw = draw();
		while (succesfulDraw) {
			succesfulDraw = draw();
		}
	}
	
	public void removeTile(Tile tile) {
		rack.removeTile(tile);
	}
	
	public void clearRack() {
		while(!rack.isEmpty()) {
			pool.addTile(rack.getTiles().removeFirst());
		}
	}
	
	public Integer getTotalTiles() {
		return rack.getSize() + pool.getSize();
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
	
	public Integer getNbPlayedTiles() {
		return nbPlayedTiles;
	}

	public void setNbPlayedTiles(Integer nbPlayedTiles) {
		this.nbPlayedTiles = nbPlayedTiles;
	}


	public void setNbPoints(Integer nbPoints) {
		this.nbPoints = nbPoints;
	}
}
