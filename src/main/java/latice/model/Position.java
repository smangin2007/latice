package latice.model;

import java.util.Objects;

public class Position {
	private Integer row;
	private Integer col;
	
	public Position(Integer row, Integer col) {
		this.row = row;
		this.col = col;
	}
	
	public Integer row() {
		return row;
	}

	public Integer column() {
		return col;
	}

	@Override
	public String toString() {
		return row.toString() + "," + col.toString();
	}
	
	
	@Override
	public int hashCode() {
		return Objects.hash(col, row);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Position other = (Position) obj;
		return Objects.equals(col, other.col) && Objects.equals(row, other.row);
	}
}
