import express from 'express'
import mysql from "mysql"


const app = express() 
const port = 8056

const db = mysql.createConnection({
    host:"db.cs.dal.ca",
    user:"csci3130_group13",
    password:"Oov6eSohqu",
    database:"csci3130_group13"
})


app.use(express.json())

// app.get("/", (req,res)=>{
//     res.json("Hello, backend")
// }
// )

app.get("/workspace",(req,res)=>{
    const q = "SELECT * FROM workspace"
    db.query(q,(err,data)=>{
        if(err) return res.json(err)
        return res.json(data)
    })
});

app.post("/workspace", (req,res)=>{
    const q = "INSERT INTO workspace (`id`, `name`) VALUES (?)";
    const values = [
        req.body.id,
        req.body.name,
    ]

    db.query(q, [values], (err,data)=>{
        if(err) return res.json(err);
        return res.json("workspace has been created");
    });
});


app.listen(port, ()=>{
    console.log("Connected to backend!")
})


