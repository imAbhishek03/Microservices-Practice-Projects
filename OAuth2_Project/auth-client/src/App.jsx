import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import toast, { Toaster } from 'react-hot-toast'

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
      <Toaster />
      <button onClick={() =>{
        toast.success("Hello")
      }}>Click Me</button>
    </>
  )
}

export default App
