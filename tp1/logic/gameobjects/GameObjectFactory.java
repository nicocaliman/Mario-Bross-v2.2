//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import java.util.Arrays;
import java.util.List;

import tp1.logic.GameWorld;

public class GameObjectFactory {

	//lista de objetos disponibles para crear
	private static final List<GameObject> availableObjects = Arrays.asList(
			new Land(),
			new ExitDoor(),
			new Goomba(),
			new Mario(),
			new Mushroom(),
			new Box()
		);
	
	public static GameObject parse (String objWords[], GameWorld game)
	{
		//recorro la lista de objetos disponibles
		for (GameObject go : availableObjects) {
			
			//parseo el posible gameObejct
			GameObject parsedGo = go.parse(objWords, game);
			
			//si no hay alguna coincidencia
			if (parsedGo != null) {
				return parsedGo;	//devuelvo el gameObject encontrado
			}
		}
		
		return null;	//devuelvo null si no he encontrado ningun objeto
	}
}
