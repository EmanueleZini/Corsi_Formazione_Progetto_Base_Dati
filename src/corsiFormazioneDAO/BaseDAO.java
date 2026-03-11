package corsiFormazioneDAO;

//Interfaccia DAO relativo alle operazioni CRUD

import java.util.List;

public interface BaseDAO<T>{

	void create(T entity);           // Inserimento
	T read(int id);                  // Lettura di un elemento
	List<T> readAll();               // Lettura di tutti gli elementi
	void update(T entity);           // Modifica
	void delete(int id);             // Eliminazione
	void delete(String id);
	T read(String id);

}


