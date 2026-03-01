import axios from 'axios'

const API_BASE_URL =
  process.env.NODE_ENV === 'production' ? '/api' : 'http://localhost:8123/api'

axios.create({
  baseURL: API_BASE_URL,
  timeout: 60000
})

export const connectSSE = (url, params, onMessage, onError) => {
  const queryString = Object.keys(params)
    .map((key) => `${encodeURIComponent(key)}=${encodeURIComponent(params[key])}`)
    .join('&')

  const fullUrl = `${API_BASE_URL}${url}?${queryString}`
  const eventSource = new EventSource(fullUrl)

  eventSource.onmessage = (event) => {
    const data = event.data
    if (onMessage) onMessage(data)
    if (data === '[DONE]') eventSource.close()
  }

  eventSource.onerror = (error) => {
    if (onError) onError(error)
    eventSource.close()
  }

  return eventSource
}

export const chatWithCounseling = (message, chatId) => {
  return connectSSE('/ai/counsel/chat/sse', { message, chatId })
}

export const chatWithTaskAgent = (message) => {
  return connectSSE('/ai/agent/chat', { message })
}

export default {
  chatWithCounseling,
  chatWithTaskAgent
}

