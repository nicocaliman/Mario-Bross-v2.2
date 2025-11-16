//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic;

import java.util.ArrayList;
import java.util.List;

import tp1.logic.gameobjects.GameItem;
import tp1.logic.gameobjects.GameObject;

public class GameObjectContainer {
	private List<GameObject> objects;
	private List<GameObject> pendingObjects;

	public GameObjectContainer() {
		objects = new ArrayList<GameObject>();
		this.pendingObjects = new ArrayList<GameObject>();
	}
	
	// Only one add method (polymorphism)
	public void add(GameObject object) {
		this.objects.add(object);	//agrego el objeto a la lista de objetos
	}
	
	public String postitionToString(Position pos) {
		StringBuilder tablero = new StringBuilder();
		
		//recorrer toda la lista de objetos del tablero
		for (GameObject gameObject : objects) 
		{
			//si el objeto esta en la posicion pos
			if (gameObject.isInPosition(pos)) {
				//agregarlo al stringbuilder
				tablero.append(gameObject.getIcon());
			}
		}
		
		return tablero.toString();	//convertir stringbuilder en una cadena de strings estatica
	}

	public void update() 
	{
		//recorrer lista de objetos
		for (GameObject gameObject : objects) {
			//si el objeto esta vivo
			if(gameObject.isAlive())
				gameObject.update();	//actualizar objeto
		}		
		
		//agregar objetos pendientes que se han creado durante una iteracion -> doInteractionsFrom()
		if (!this.pendingObjects.isEmpty()) {
			for (GameObject gameObject : pendingObjects) {
				this.objects.add(gameObject);
			}		
			this.pendingObjects.clear();	//vaciar lista de objetos pendientes
		}
		
		//borrar objetos muertos de la lista de objetos
		this.clean();					
	}
	
	//borrar goombas muertos de su lista
		private void clean() {
		    List<GameObject> objectsVivos = new ArrayList<>(); // nuevo arraylist solo con los que siguen vivos
		    for (GameObject go : this.objects) {
		        if (go.isAlive()) {
		            objectsVivos.add(go);
		        }
		    }
		    objects = objectsVivos; // sustituimos la lista original por la nueva
		}

	public boolean isSolid(Position pos) {
		int i = 0;
		boolean solid = false;
		
		//mientras no se llegue al final de la lista de objetps y no sea solido
		while(i < this.objects.size() && !solid)
		{
			GameObject go = this.objects.get(i);
			
			//si el objeto esta en la posicion y es solido
			if (go.isInPosition(pos) && go.isSolid()) 
			{
				solid = true;		//objeto solido encontrado
			}
			
			++i;
		}
		
		return solid;
	}

	public void doInteractionsFrom(GameItem other) 
	{
		// realizar comprobacion bidireccional
		for (GameObject gameObject : objects) {
			//los 2 objetos deben estar vivos para interactuar
			if (other.isAlive() && gameObject.isAlive()) {
				other.interactWith(gameObject);
				gameObject.interactWith(other);
			}
		}
	}
	
	//agrego objetos pendientes de agregar a la lista de objetos a la lista de objetos pendientes
	public void addPendingObjects(GameObject go) {
		this.pendingObjects.add(go);		
	}
	
	//metodo toString() que representa la lista de objetos
	@Override
	public String toString()
	{
		StringBuilder sb = new StringBuilder();	//cadena dinamica
		
	    for (GameObject obj : objects) {
	        sb.append(obj.toString()).append("\n");
	    }
	    
	    return sb.toString();	//cadena fija
	}

}
