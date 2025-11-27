import Signup from "./User_Management/signupform"; 
import ForgotPassword from "./User_Management/forgotpasswordform"; 
import { BrowserRouter, Routes,Route } from "react-router-dom";


function App() {
  return (
    <div className="page">   
    <BrowserRouter>
         <Routes>
              <Route path='/' element={<Signup/>}/>
              <Route path='/forgot' element={<ForgotPassword/>} />

         </Routes>
    </BrowserRouter>
    </div>
      //<ForgotPassword />
    

  );
} 

export default App;