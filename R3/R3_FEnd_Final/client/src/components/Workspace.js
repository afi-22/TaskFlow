import React, { useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import Header from "./Header";
import Home from "./Home";
import EmptyBoard from './EmptyBoard';
import boardsSlice from "../redux/boardsSlice";

function Workspace() {
  const [isBoardModalOpen, setIsBoardModalOpen] = useState(false);
  const dispatch = useDispatch();
  const boards = useSelector((value) => value.boards);
  const activeBoard = boards.find((boards) => boards.isActive);  
  const [searchQuery, setSearchQuery] = useState("");   

  const handleSearch = (query) => {
    setSearchQuery(query);
  }; 
  const [selectedFilter, setSelectedFilter] = useState("all");

  

  const handleFilter = (filterOption) => {
    setSelectedFilter(filterOption);
  };

  const filteredTasks = boards.reduce((acc, board) => {
    const filteredColumns = board.columns.map((column) => {
      let filteredTasks = column.tasks;

      if(searchQuery){
        filteredTasks = filteredTasks.filter((task) => 
          task.title.toLowerCase().includes(searchQuery.toLowerCase())
        );
      }

      if (selectedFilter === "dueToday") {
        const today = new Date().toISOString().slice(0, 10);
        filteredTasks = column.tasks.filter((task) => task.dueDate === today);
      } else if (selectedFilter === "dueThisWeek") {
        const today = new Date();
        const nextWeek = new Date(today);
        nextWeek.setDate(today.getDate() + 7);
        const startDate = today.toISOString().slice(0, 10);
        const endDate = nextWeek.toISOString().slice(0, 10);
        filteredTasks = column.tasks.filter(
          (task) => task.dueDate >= startDate && task.dueDate <= endDate
        );
      } else if (selectedFilter === "overdue") {
        const today = new Date().toISOString().slice(0, 10);
        filteredTasks = column.tasks.filter((task) => task.dueDate < today);
      }

      return { ...column, tasks: filteredTasks };
    });

    return [...acc, { ...board, columns: filteredColumns }];
  }, []);
 

  if (!activeBoard && boards.length > 0)
    dispatch(boardsSlice.actions.setBoardActive({ index: 0 })); 

  return (
    <div className=" overflow-hidden overflow-x-scroll">
      <>
        <Header
          setIsBoardModalOpen={setIsBoardModalOpen}
          isBoardModalOpen={isBoardModalOpen}
          handleSearch={handleSearch} 
          handleFilter={handleFilter}
        />
        {boards.length > 0 ?
        <>
          <Home
            setIsBoardModalOpen={setIsBoardModalOpen}
            isBoardModalOpen={isBoardModalOpen}
            boards={filteredTasks} // Pass the filtered tasks to Home component
          />
        </>
        :
        <>
          <EmptyBoard type='add'/>
        </>
      }
        
      </>
    </div>
  );
}

export default Workspace;
