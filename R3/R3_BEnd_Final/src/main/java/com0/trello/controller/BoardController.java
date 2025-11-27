package com0.trello.controller;
import com0.trello.model.Board;
import com0.trello.service.BoardServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/board")
public class BoardController {

    @Autowired
    BoardServiceImpl boardService;

    @PostMapping("/save")
    public String createBoard(@RequestBody Board board){
        return boardService.createBoard(board);
    }

    @DeleteMapping("/delete/{boardId}")
    public String deleteBoard(@PathVariable int boardId) {return boardService.deleteBoard(boardId);}
}
