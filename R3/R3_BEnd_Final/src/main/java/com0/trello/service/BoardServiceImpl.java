package com0.trello.service;
import com0.trello.model.Board;
import com0.trello.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BoardServiceImpl implements BoardService {
    @Autowired
    BoardRepository boardRepository;
    @Override
    public String createBoard(Board board){
        if (board == null) {
            return "Board data cannot be null";
        }
        String name;
        String description;
        int workspace_id;
        boardRepository.save(board);
        return "Data for the Board has been successfully created!";
    }
    @Override
    public String deleteBoard(int boardId){
        if (boardId <= 0) {
            return "Invalid board ID";
        }
        boardRepository.deleteById(boardId);
        return "Board Delete successfully";
    }






}
