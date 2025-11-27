import React, { useState } from "react";
import dropdown from "../assets/logo_dropdown.svg";
import HeaderDropDown from "./HeaderDropDown";
import DropDownMenu from "./DropDownMenu";
import AddEditTaskModal from "../modals/AddEditTaskModal";
import AddEditBoardModal from "../modals/AddEditBoardModal";
import { useDispatch, useSelector } from "react-redux";
import DeleteModal from "../modals/DeleteModal";
import boardsSlice from "../redux/boardsSlice";

function Header({ setIsBoardModalOpen, isBoardModalOpen, handleSearch, handleFilter }) {
  const [openDropdown, setOpenDropdown] = useState(false);
  const [isDropDownMenuOpen, setIsDropDownMenuOpen] = useState(false);
  const [boardType, setBoardType] = useState("add");
  const boards = useSelector((value) => value.boards);
  const board = boards.find((boards) => boards.isActive);
  const [isDeleteModalOpen, setIsDeleteModalOpen] = useState(false);
  const [isTaskModalOpen, setIsTaskModalOpen] = useState(false);
  const dispatch = useDispatch();
 
  const setOpenEditModal = () => {
    setIsBoardModalOpen(true);
    setIsDropDownMenuOpen(false);
  };
  const setOpenDeleteModal = () => {
    setIsDeleteModalOpen(true);
    setIsDropDownMenuOpen(false);
  };

  const onDeleteBtnClick = (e) => {
    if (e.target.textContent === "Delete") {
      dispatch(boardsSlice.actions.deleteBoard());
      dispatch(boardsSlice.actions.setBoardActive({ index: 0 }));
      setIsDeleteModalOpen(false);
    } else {
      setIsDeleteModalOpen(false);
    }
  }; 

  const [searchQuery, setSearchQuery] = useState("");
  const [selectedFilter, setSelectedFilter] = useState("all");

  const handleChange = (e) => {
    setSearchQuery(e.target.value); 
    handleSearch(e.target.value);
  }; 

  const handleFilterChange = (e) => {
    setSelectedFilter(e.target.value); 
    handleFilter(e.target.value);
  }

  return (
    <div className=" p-4 fixed left-0 bg-[#3f3f42] z-50 right-0 ">
      <header className=" flex justify-between items-center  ">
        {/* Left */}
        <div className=" flex items-center space-x-2  md:space-x-4">
          <h3 className=" text-white font-bold md:text-3xl hidden md:inline-block font-mono">
            Trello </h3>
          <div className=" flex items-center ">
            <h3 className=" text-white max-w-[200px] md:text-2xl text-xl font-bold md:ml-19 font-mono ">
              {board.name} </h3>
          </div>
        </div>  

        <input  
          type="text"
          placeholder="Search tasks..." 
          value={searchQuery} 
          onChange={handleChange}
        /> 

      <select value={selectedFilter} onChange={handleFilterChange}>
        <option value="all">All</option>
        <option value="dueToday">Due Today</option>
        <option value="dueThisWeek">Due This Week</option>
        <option value="overdue">Overdue</option>
      </select>

        {/* Right */}
        <div className=" flex space-x-10 items-center md:space-x-6 ">
          <button
            className=" button hidden md:block "
            onClick={() => {
              setIsTaskModalOpen((prevState) => !prevState);
            }}
          >
            Add Tasks
          </button>

          <img
            onClick={() => {
              setBoardType("edit");
              setOpenDropdown(false)
              setIsDropDownMenuOpen((prevState) => !prevState);
            }}
            src={dropdown}
            alt="dropdown"
            className=" cursor-pointer h-6"
          />
          {isDropDownMenuOpen && (
            <DropDownMenu
              type="Boards"
              setOpenEditModal={setOpenEditModal}
              setOpenDeleteModal={setOpenDeleteModal}
            />
          )}
        </div>

        {openDropdown && (
          <HeaderDropDown
            setOpenDropdown={setOpenDropdown}
            setIsBoardModalOpen={setIsBoardModalOpen}
          />
        )}
      </header>
      {isTaskModalOpen && (
        <AddEditTaskModal
          setIsAddTaskModalOpen={setIsTaskModalOpen}
          type="add"
          device="mobile"
        />
      )}

      {isBoardModalOpen && (
        <AddEditBoardModal
          setBoardType={setBoardType}
          type={boardType}
          setIsBoardModalOpen={setIsBoardModalOpen}
        />
      )}
      {isDeleteModalOpen && (
        <DeleteModal
          setIsDeleteModalOpen={setIsDeleteModalOpen}
          type="board"
          title={board.name}
          onDeleteBtnClick={onDeleteBtnClick}
        />
      )}
    </div>
  );
}

export default Header;
