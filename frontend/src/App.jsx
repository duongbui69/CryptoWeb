import { useState } from 'react'
import { encryptText, decryptText } from './api'

function App() {
  const [text, setText] = useState('')
  const [algorithm, setAlgorithm] = useState('caesar')
  const [key, setKey] = useState('')
  const [key2, setKey2] = useState('')
  const [result, setResult] = useState('')

  const handleEncrypt = async () => {
    try {
      const res = await encryptText({ algorithm, text, key, key2 })
      setResult(res.data.result)
    } catch (e) {
      alert('Lỗi encrypt')
    }
  }

  const handleDecrypt = async () => {
    try {
      const res = await decryptText({ algorithm, text, key, key2 })
      setResult(res.data.result)
    } catch (e) {
      alert('Lỗi decrypt')
    }
  }

  return (
    <div className="app">
      <h1>🔐 Crypto Web</h1>

      <textarea
        placeholder="Nhập văn bản..."
        value={text}
        onChange={(e) => setText(e.target.value)}
      />

      <select value={algorithm} onChange={(e) => setAlgorithm(e.target.value)}>
        <option value="caesar">Caesar</option>
        <option value="vigenere">Vigenere</option>
        <option value="affine">Affine</option>
        <option value="monoalphabetic">Monoalphabetic</option>
        <option value="rowtransposition">Row Transposition</option>
        <option value="playfair">Playfair</option>
        <option value="hill">Hill</option>
        <option value="des">DES</option>
        <option value="aes">AES</option>
        <option value="rsa">RSA</option>
      </select>

      <input
        placeholder="Key"
        value={key}
        onChange={(e) => setKey(e.target.value)}
      />

      <input
        placeholder="Key 2 (Affine/RSA)"
        value={key2}
        onChange={(e) => setKey2(e.target.value)}
      />

      <div className="buttons">
        <button onClick={handleEncrypt}>Encrypt</button>
        <button onClick={handleDecrypt}>Decrypt</button>
      </div>

      <textarea value={result} readOnly placeholder="Kết quả..." />
    </div>
  )
}

export default App