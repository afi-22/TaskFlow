import React from "react";

function DropDownMenu({ type, setOpenEditModal, setOpenDeleteModal }) {
  return (
    <div
      className={
        type === "WorkSpaces"
          ? " absolute  top-20  right-8"
          : " absolute  top-20  right-4"
      }
    >
      <div className=" flex w-70 justify-self-auto ">
        <div className=" w-50 z-80 font-medium shadow-md bg-slate-300
        space-y-6 py-5 px-5 rounded-lg h-auto pr-30">
          <p
            onClick={() => {
              setOpenEditModal();
            }}
            className=" cursor-pointer dark:text-gray-600 "
          >
            Edit
          </p>

          <p
            onClick={() => setOpenDeleteModal()}
            className=" cursor-pointer text-red-600"
          >
            Delete
          </p>
        </div>
      </div>
    </div>
  );
}

export default DropDownMenu;
