import React from "react";
import {  useSelector } from "react-redux";

function HeaderDropDown({ setOpenDropdown, setIsBoardModalOpen }) {
  const boards = useSelector((state) => state.boards);

  return (
    <div
      className=" py-10 px-6 absolute  left-0 right-0 bottom-[-100vh] top-16 dropdown "
      onClick={(e) => {
        if (e.target !== e.currentTarget) {
          return;
        }
        setOpenDropdown(false);
      }}
    >
      {/* DropDown Modal */}

      <div className=" bg-black dark:bg-[#2b2c37] shadow-md shadow-[#364e7e1a] w-full py-4 rounded-xl">
        <h3 className=" dark:text-gray-300 text-gray-600 font-bold mx-4 mb-8 ">
           All WorkSpaces ({boards?.length})
        </h3>
      </div>
    </div>
  );
}

export default HeaderDropDown;
