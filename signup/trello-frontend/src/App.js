import Login from "./User_Management/login";
import Signup from "./User_Management/signupform";   
import { BrowserRouter, Routes,Route } from "react-router-dom";



function App() {
  return (

    <div className="page">  

    <BrowserRouter>

         <Routes>

              <Route path='/' element={<Signup/>}/>

              <Route path='/login' element={<Login/>} />




         </Routes>

    </BrowserRouter>

    </div>

   




  );
} 

export default App;