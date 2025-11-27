import React, { useEffect, useState } from "react";
import { useSelector } from "react-redux";
import AddEditBoardModal from "../modals/AddEditBoardModal";
import Column from "./Columns";
import EmptyBoard from "./EmptyBoard";
import Sidebar from "./Sidebar"; 
import Task from "./Task"; 

function Home() { 
  const [windowSize, setWindowSize] = useState([
    window.innerWidth,
    window.innerHeight,
  ]);

  useEffect(() => {
    const handleWindowResize = () => {
      setWindowSize([window.innerWidth, window.innerHeight]);
    };

    window.addEventListener("resize", handleWindowResize);

    return () => {
      window.removeEventListener("resize", handleWindowResize);
    };
  });

  const [isBoardModalOpen, setIsBoardModalOpen] = useState(false);
  const boards = useSelector((value) => value.boards);
  const board = boards.find((board) => board.isActive === true);
  const columns = board.columns;

  const [isSideBarOpen, setIsSideBarOpen] = useState(true);

  return ( 

    
    <div
      className={
        windowSize[0] >= 780 && isSideBarOpen
          ? "bg-[#1f1d1d]  scrollbar-hide h-screen flex overflow-x-scroll gap-6 ml-[261px]"
          : "bg-[#73777e]  scrollbar-hide h-screen flex overflow-x-scroll gap-6 "
      }
    > 
     

      {windowSize[0] >= 780 && (
        <Sidebar
          setIsBoardModalOpen={setIsBoardModalOpen}
          isBoardModalOpen={isBoardModalOpen}
          isSideBarOpen={isSideBarOpen}
          setIsSideBarOpen={setIsSideBarOpen}
        />
      )} 

      {/* <div>
        {boards.map((board, boardIndex) => (
          <div key={boardIndex}>
            <h3>{board.title}</h3>
            {board.columns.map((column, colIndex) => (
              <div key={colIndex}>
                <h4>{column.title}</h4>
                {column.tasks.map((task, taskIndex) => (
                  <Task
                    key={taskIndex}
                    colIndex={colIndex}
                    taskIndex={taskIndex}
                  />
                ))}
              </div>
            ))}
          </div>
        ))}
      </div>  */}

      {/* Columns Section */}
      {columns.length > 0 ? (
        <>
          {columns.map((col, index) => (
            <Column key={index} colIndex={index} />
          ))}
          <div
            onClick={() => {
              setIsBoardModalOpen(true);
            }}
            className=" h-screen flex justify-center items-center text-xl hover:text-[#6399e5] transition duration-100 cursor-pointer bg-[#5d5f62] mb-2 mx-5 pt-[120px] min-w-[280px] text-[#bfc4cb] mt-[100px] rounded-lg "
          >
            Add New Board
          </div>
        </>
      ) : (
        <>
          <EmptyBoard type="edit" />
        </>
      )}
      {isBoardModalOpen && (
        <AddEditBoardModal
          type="edit"
          setIsBoardModalOpen={setIsBoardModalOpen}
        />
      )}
    </div>
  );
}

export default Home;
