package  com.jad.choreography;

import java.util.Date;
import java.util.List;

public interface IChoreography {

	String getName();

	IChoreographer getChoreographer();

	Date getCreationDate();

	List<IGesture> getGestures();

	List<ISpectacle> getSpectacles();

	void addGesture(IGesture gesture);

	void addSpectacle(ISpectacle spectacle);

}