import React, { useState } from 'react'

export default function App() {
  const [submitting, setSubmitting] = useState(false)
  const [message, setMessage] = useState('')

  async function handleSubmit(event) {
    event.preventDefault()
    const form = event.currentTarget
    const formData = new FormData(form)

    setSubmitting(true)
    setMessage('')

    try {
      const response = await fetch('/api/workouts', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          exerciseName: formData.get('exerciseName'),
          weight: Number(formData.get('weight')),
          reps: Number(formData.get('reps')),
          sets: Number(formData.get('sets')),
        }),
      })

      if (!response.ok) {
        throw new Error('등록 요청에 실패했습니다.')
      }

      const workout = await response.json()
      form.reset()
      setMessage(`${workout.exerciseName} 기록이 등록되었습니다. (ID: ${workout.id})`)
    } catch {
      setMessage('운동 기록을 등록하지 못했습니다.')
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <main>
      <h1>운동 기록</h1>

      <form onSubmit={handleSubmit}>
        <p>
          <label htmlFor="exerciseName">운동명</label><br />
          <input id="exerciseName" name="exerciseName" type="text" maxLength="100" required />
        </p>

        <p>
          <label htmlFor="weight">중량</label><br />
          <input id="weight" name="weight" type="number" min="0" step="0.01" required />
        </p>

        <p>
          <label htmlFor="reps">횟수</label><br />
          <input id="reps" name="reps" type="number" min="1" step="1" required />
        </p>

        <p>
          <label htmlFor="sets">세트</label><br />
          <input id="sets" name="sets" type="number" min="1" step="1" required />
        </p>

        <button type="submit" disabled={submitting}>
          {submitting ? '등록 중...' : '등록'}
        </button>
      </form>

      <p aria-live="polite">{message}</p>
    </main>
  )
}
