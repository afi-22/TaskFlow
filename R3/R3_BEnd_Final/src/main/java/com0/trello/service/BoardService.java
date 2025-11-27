package com0.trello.service;

import com0.trello.model.Board;

public interface BoardService {

    String createBoard(Board board);

    String deleteBoard(int boardId);
}
