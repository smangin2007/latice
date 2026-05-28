package latice.view;

import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import latice.model.Position;

public class SquareView extends StackPane{

	private Position position;
	private ImageView imageView;

	public SquareView(Position position,ImageView imageView) {
		super(imageView);
		this.position = position;
	}

	public Position getPosition() {
		return position;
	}

	public ImageView getImageView() {
		return imageView;
	}
}
