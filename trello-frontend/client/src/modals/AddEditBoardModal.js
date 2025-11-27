import React, { useState } from "react";
import crossIcon from "../assets/logo_cross.svg";
import boardsSlice from "../redux/boardsSlice";
import { v4 as uuidv4 } from "uuid";
import { useDispatch, useSelector } from "react-redux";
// import { Link } from 'react-router-dom';





function AddEditBoardModal({ setIsBoardModalOpen, type , }) {
  const dispatch = useDispatch();
  const [isFirstLoad, setIsFirstLoad] = useState(true);
  const [name, setName] = useState("");
  const [newColumns, setNewColumns] = useState([
    { name: "Todo", tasks: [], id: uuidv4() },
    { name: "Doing", tasks: [], id: uuidv4() },
    { name: "Done", tasks: [], id: uuidv4() },
  ]);
  const [isValid, setIsValid] = useState(true);
  const board = useSelector((value) => value.boards).find(
    (board) => board.isActive
  );

  if (type === "edit" && isFirstLoad) {
    setNewColumns(
      board.columns.map((col) => {
        return { ...col, id: uuidv4() };
      })
    );
    setName(board.name);
    setIsFirstLoad(false);
  }

  const validate = () => {
    setIsValid(false);
    if (!name.trim()) {
      return false;
    }
    for (let i = 0 ; i < newColumns.length ; i++) {
      if (!newColumns[i].name.trim()) {
        return false;
      }
    }
    setIsValid(true);
    return true;
  };

  const onChange = (id, newValue) => {
    setNewColumns((prevState) => {
      const newState = [...prevState];
      const column = newState.find((col) => col.id === id);
      column.name = newValue;
      return newState;
    });
  };

  const onDelete = (id) => {
    setNewColumns((prevState) => prevState.filter((el) => el.id !== id));
  };

  const onSubmit = (type) => {
    setIsBoardModalOpen(false);
    if (type === "add") {
      dispatch(boardsSlice.actions.addBoard({ name, newColumns }));
    } else {
      dispatch(boardsSlice.actions.editBoard({ name, newColumns }));
    }
  };

  return (
    <div
      className="  fixed right-0 top-0 px-2 py-4 overflow-scroll scrollbar-hide  z-50 left-0 bottom-0 
      justify-center items-center flex dropdown "
      onClick={(e) => {
        if (e.target !== e.currentTarget) {
          return;
        }
        setIsBoardModalOpen(false);
      }}
    >
      <div
        className=" scrollbar-hide overflow-y-scroll max-h-[95vh]  bg-white text-black font-bold
       shadow-md shadow-[#364e7e1a] max-w-md mx-auto my-auto w-full px-8  py-8 rounded-xl"
      >
        <h3 className=" text-lg ">
          {type === "edit" ? "Edit Board" : "Add New Workspace"} 
        </h3>

        {/* Workspace Name */}

        <div className="mt-8 flex flex-col space-y-2">
          <label className="  text-sm text-gray-500">
            WorkSpace Name
          </label>
          <input
            className=" bg-transparent  px-4 py-2 rounded-md text-sm border-[0.5px] border-gray-600 focus:outline-[#4f7ff0] outline-1 ring-0 "
            value={name}
            onChange={(e) => setName(e.target.value)}
            id="board-name-input"
          />
        </div>

        {/* Board Columns */}

        <div className="mt-8 flex flex-col space-y-2">
          <label className=" text-sm text-gray-500">
            Edit WorkSpace Boards
          </label>

          {newColumns.map((column, index) => (
            <div key={index} className=" flex items-center w-full ">
              <input
                className=" bg-transparent flex-grow px-4 py-2 rounded-md text-sm  border-[0.5px] border-gray-600 focus:outline-[#3579d9] outline-[1px]  "
                onChange={(e) => {
                  onChange(column.id, e.target.value);
                }}
                type="text"
                value={column.name}
              />
              <img
                src={crossIcon}
                onClick={() => {
                  onDelete(column.id);
                }}
                className=" m-4 cursor-pointer "
              />
            </div>
          ))}
          <div>
            <button
              className=" w-full items-center rounded-lg hover:opacity-70  text-white bg-[#1d80dc] py-1.5 "
              onClick={() => {
                setNewColumns((state) => [
                  ...state,
                  { name: "", tasks: [], id: uuidv4() },
                ]);
              }}
            >
              Add New Boards
            </button>


            <button
              className=" w-full items-center rounded-lg hover:opacity-70 mt-6 relative text-white bg-[#1d80dc] py-1.5 "
              onClick={() => {
            
              }}
            >
              Add Memebers
            </button>

            {/* <Link to="./components/members">
            <button
            className="w-full items-center rounded-lg hover:opacity-70 mt-6 relative text-white bg-[#1d80dc] py-1.5"
            >
            Add Members
            </button>
            </Link> */}

            <button
              onClick={() => {
                const isValid = validate();
                if (isValid === true) onSubmit(type);
              }}
              className=" w-full rounded-lg items-center hover:opacity-70 mt-6 relative  text-white bg-[#1d80dc] py-1.5"
            >
              {type === "add" ? "Create New Workspace" : "Save Changes"}
             {/* Save WorkSpace */}
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}

export default AddEditBoardModal;



