package com0.trello.service;
import com0.trello.model.Board;
import com0.trello.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BoardService {
    @Autowired
    BoardRepository boardRepository;
    public String createBoard(Board board){
        String name;
        String description;
        int workspace_id;
        boardRepository.save(board);
        return "Data for the Board has been successfully created!";


    }
}
