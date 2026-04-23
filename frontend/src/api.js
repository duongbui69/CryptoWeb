import axios from 'axios'

const API = axios.create({
  baseURL: import.meta.env.VITE_API_URL,
})

export const encryptText = (data) => API.post('/encrypt', data)
export const decryptText = (data) => API.post('/decrypt', data)