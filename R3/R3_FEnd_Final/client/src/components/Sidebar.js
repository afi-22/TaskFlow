import React, { useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import boardsSlice from "../redux/boardsSlice";
import AddEditBoardModal from "../modals/AddEditBoardModal";

function Sidebar({ isSideBarOpen, setIsSideBarOpen }) {
  const dispatch = useDispatch();
  const [isBoardModalOpen, setIsBoardModalOpen] = useState(false);
  const boards = useSelector((state) => state.boards);

  return (
    <div>
      <div
        className={
          isSideBarOpen
            ? `min-w-[261px] bg-white fixed top-[72px] h-screen items-center left-0 z-25`
            : ` bg-[#909093] top-auto bottom-10 justify-center items-center 
            hover:opacity-80 cursor-pointer  p-0 transition duration-300 transform fixed felx w-[48px] h-[48px] `
        }
      >
        <div>
          {/* modify modal  */}

          {isSideBarOpen && (
            <div className=" bg-black w-full py-20">
              <h3 className=" text-slate-200 mx-6 mb-8 font-bold ">
                All WorkSpaces ( {boards?.length} )
              </h3>

              <div className=" dropdown-borad flex flex-col h-[70vh] justify-between ">
                <div>
                  {boards.map((board, index) => (
                    <div
                      className={` flex items-baseline space-x-2 px-5 mr-8 rounded-r-full duration-500 
                      ease-in-out py-4 cursor-pointer hover:bg-[#635fc71a] hover:text-[#518be2]  ${
                        board.isActive &&
                        " bg-[#5a5a61] rounded-r-full text-white mr-8 "
                      } `}
                      key={index}
                      onClick={() => {
                        dispatch(boardsSlice.actions.setBoardActive({ index }));
                      }}
                    >
                      <div className=" filter-white h-4 " />{" "}
                      <p className=" text-lg text-white font-bold"> {board.name} </p>
                    </div>
                  ))}

                  <div
                    className=" flex items-baseline space-x-2 mr-8 rounded-r-full duration-500 ease-in-out cursor-pointer 
                    text-[#5288cf] px-5 py-4 hover:bg-[#635fc71a] hover:text-[#336fde] "
                    onClick={() => {
                      setIsBoardModalOpen(true);
                    }}
                  >
                    <div className=" filter-white h-4 " />
                    <p className=" text-md text-white font-bold "> Add New WorkSpace </p>
                  </div>
                </div>
              </div>
            </div>
          )}
        </div>
      </div>

      {isBoardModalOpen && (
        <AddEditBoardModal
          type="add"
          setIsBoardModalOpen={setIsBoardModalOpen}
        />
      )}
    </div>
  );
}

export default Sidebar;
