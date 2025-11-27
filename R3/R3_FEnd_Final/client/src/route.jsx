// import { Navigate, useRoutes } from "react-router-dom";
// import members from ".src/components/Member";
// import CreateWorkspace from "./pages/CreateWorkspace";
// import AuthGuard from "./guard/AuthGuard";
// import Register from "./pages/Register";

// export default function Router() {
//   return useRoutes([
//     {
//       path: "/",
//       element: <LogoOnlyLayout />,
//       children: [
//         {
//           index: true,
//           element: <Navigate to="/register" />,
//         },
//         {
//           path: "login",
//           element: <Login />,
//         },
//         { path: "register", element: <Register /> },
//         { path: "home", element: <AuthGuard />,
//         children:[{
//           index: true,
//           element: <Home />
//         },
//       ],
//     },
//         { path: "board", element: <BoardContainer /> },
//         { path: "member",element: <Member />},
//         { path: "createWorkspace", element: <CreateWorkspace />}
//       ],
//     },
//   ]);
// }
