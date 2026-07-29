

import './App.css'
import Sidebar from './components/sidebar/sidebar'
import CurrentPage from './pages/CurrentPage'




function App() {

  return (
    <div className='content'>
      <Sidebar/>
      <div className='page-container'>
        <CurrentPage/>
      </div>
    </div>
  )
}

export default App
