//Grupo 26: Nicolae Gabriel Caliman
package tp1.logic.gameobjects;

import tp1.logic.GameWorld;
import tp1.logic.Position;

public abstract class GameObject implements GameItem
{
	protected Position pos; 
	protected boolean isAlive;	//estaba en private
	protected GameWorld game; 
	
	public GameObject(GameWorld game, Position pos)
	{
		this.isAlive = true;
		this.pos = pos;
		this.game = game;
	}
	
	GameObject()
	{
		this.isAlive = true;
	    this.pos = null;	//lo pone el parse
	    this.game = null;	//lo pone el parse
	}
		
	//comprobar si el objeto esta en la posicion pos
	public boolean isInPosition(Position p) { return this.pos.equals(p); }
 	
	//comprobar si el objeto esta vivo
	public boolean isAlive() { return isAlive; }
	
	//el objeto muere
	public void dead() { this.isAlive = false; }
	
	//comprobar si el objeto es solido (= land)
	public boolean isSolid() { return false; }
	
	//actualizar game object
	public abstract void update();
	
	//icono del objeto
	public abstract String getIcon();
	
	protected abstract String getName();
	
	protected abstract String getShortcut();
	
	public abstract GameObject copy();
	
	protected GameObject parse(String[] objWords, GameWorld game)
	{
		GameObject go = null;
		
		//si el 2o elemento del array coincide con el nombre o shortcut de alguno de los objetos que estan en la lista de disponibles
		if (getName().equalsIgnoreCase(objWords[1]) || getShortcut().equalsIgnoreCase(objWords[1])) 
		{			
			go = this.copy(); //instancia para inicializar el objeto
			
			//si tengo [posicion] [nombreObjeto]...
			if (objWords.length >= 2) 
			{
				go.pos = parsePosition(objWords[0]);	//parsear posicion
				
				//si las coordenadas son correctas
				if (go.pos != null) {
					go.game = game;					
				}
				else
					go = null;
			}
		}
		
		return go;
	}
	
	//parsear posicion del string procedente de addGameObject command
	private Position parsePosition(String position) 
	{
		//queda esto en el array de string -> [x][y]
	    String[] coords = position.replace("(", "").replace(")", "").split(",");
	    
	    int x = Integer.parseInt(coords[0]);	//paso de string a int
	    int y = Integer.parseInt(coords[1]);	//paso de string a int
	    
	    //Creo la posicion parseada
	    Position parsed = new Position(x, y);
	    
	    //si esta dentro del rango del tablero, devolvemos la instancia creada, sino null
	    return parsed.isInBoard() ? parsed : null;
	}
	
	@Override
	public String toString()
	{
		return this.getName() + (this.isAlive() ? " [alive] " : " [dead] ") + this.pos;				
	}
}
