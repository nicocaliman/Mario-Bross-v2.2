//Grupo 26: Nicolae Gabriel Caliman
package tp1.control.commands;

import java.util.Arrays;
import tp1.logic.GameModel;
import tp1.logic.gameobjects.GameObject;
import tp1.view.GameView;
import tp1.view.Messages;

public class AddObjectCommand extends AbstractCommand {

    private static final String NAME = Messages.COMMAND_ADD_OBJECT_NAME;
    private static final String SHORTCUT = Messages.COMMAND_ADD_OBJECT_SHORTCUT;
    private static final String DETAILS = Messages.COMMAND_ADD_OBJECT_DETAILS;
    private static final String HELP = Messages.COMMAND_ADD_OBJECT_HELP;
    
    private String[] objectWords; // guardamos el texto del objeto

    public AddObjectCommand() {
        super(NAME, SHORTCUT, DETAILS, HELP);
    }

    @Override
    public void execute(GameModel game, GameView view) {
        //Intento crear el objeto
        GameObject obj = game.parseObject(this.objectWords);	//llamo a un metodo creado en Game, que llama al parse de GameObject

        //si no se ha encontrado el objeto entre la lista de objetos disponibles en el juego
        if (obj == null) {
            String description = String.join(" ", objectWords);					//junto los elementos de las celdas del array de string en un solo string
            view.showError(Messages.INVALID_GAME_OBJECT.formatted(description));
        } 
        
        else	//si se encuentra el objeto
        {
            game.addGameObject(obj);	//llamo a un metodo creado el Game para agregar el objeto parseado a la lista de objetos del juego		
            view.showGame();			//muestro el tablero 
        }
    }

    @Override
    public Command parse(String[] commandWords) {
        Command c = null;

        //si el primer elemento del array coincide con el nombre o shortcut de algun comando de la lista disponible 
        //y la longitud del array de strings es >= 3 && <= 5
        if (this.matchCommandName(commandWords[0]) && (commandWords.length >= 3 && commandWords.length <= 5)) {
        	//objectWords =[posicion] [nombreObject] [direccion] <[big-small]>
        	this.objectWords = Arrays.copyOfRange(commandWords, 1, commandWords.length);	//pillo los elementos desde 1 hasta commandWords.length-1
            c = this;
        }
        
        return c;
    }
}
