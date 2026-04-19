import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { api, getApiErrorMessage } from '../lib/api'
import { normalizePageData } from '../lib/utils'
import Loading from '../components/Loading'
import EmptyState from '../components/EmptyState'

const initialCategory = { name: '', description: '' }
const initialTag = { name: '' }

export default function AdminPage() {
  const [categories, setCategories] = useState([])
  const [tags, setTags] = useState([])
  const [users, setUsers] = useState([])
  const [publishedBlogs, setPublishedBlogs] = useState(normalizePageData())
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [success, setSuccess] = useState('')
  const [categoryForm, setCategoryForm] = useState(initialCategory)
  const [tagForm, setTagForm] = useState(initialTag)
  const [publishBlogId, setPublishBlogId] = useState('')

  const loadData = async () => {
    setLoading(true)
    setError('')
    try {
      const [categoriesRes, tagsRes, usersRes, blogsRes] = await Promise.all([
        api.get('/categories'),
        api.get('/tags'),
        api.get('/admin/users'),
        api.get('/blogs', { params: { page: 0, size: 10, sort: 'createdAt,desc' } }),
      ])
      setCategories(categoriesRes.data)
      setTags(tagsRes.data)
      setUsers(usersRes.data)
      setPublishedBlogs(normalizePageData(blogsRes.data))
    } catch (err) {
      setError(getApiErrorMessage(err))
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    loadData()
  }, [])

  const handleCreateCategory = async (event) => {
    event.preventDefault()
    setError('')
    setSuccess('')
    try {
      const response = await api.post('/admin/categories', categoryForm)
      setSuccess(`Tạo category thành công: ${response.data.name}`)
      setCategoryForm(initialCategory)
      await loadData()
    } catch (err) {
      setError(getApiErrorMessage(err))
    }
  }

  const handleCreateTag = async (event) => {
    event.preventDefault()
    setError('')
    setSuccess('')
    try {
      const response = await api.post('/admin/tags', tagForm)
      setSuccess(`Tạo tag thành công: ${response.data.name}`)
      setTagForm(initialTag)
      await loadData()
    } catch (err) {
      setError(getApiErrorMessage(err))
    }
  }

  const handleChangeRole = async (userId, role) => {
    try {
      const response = await api.put(`/admin/users/${userId}/role`, { role })
      setSuccess(`Đổi role thành công cho ${response.data.username}`)
      await loadData()
    } catch (err) {
      setError(getApiErrorMessage(err))
    }
  }

  const handlePublishById = async (event) => {
    event.preventDefault()
    setError('')
    setSuccess('')
    try {
      const response = await api.put(`/admin/blogs/${publishBlogId}/publish`)
      setSuccess(`Đã publish blog: ${response.data.title}`)
      setPublishBlogId('')
      await loadData()
    } catch (err) {
      setError(getApiErrorMessage(err))
    }
  }

  const handleHideComment = async (commentId) => {
    try {
      await api.put(`/admin/comments/${commentId}/hide`)
      setSuccess('Đã ẩn comment thành công')
      await loadData()
    } catch (err) {
      setError(getApiErrorMessage(err))
    }
  }

  if (loading) return <Loading text="Đang tải dữ liệu quản trị..." />

  return (
    <div className="stack-lg">
      <div>
        <h1>Trang quản trị</h1>
        <p className="muted-text">Front-end này bám theo đúng các endpoint admin mà backend hiện có.</p>
      </div>

      {error && <div className="alert alert-error">{error}</div>}
      {success && <div className="alert alert-success">{success}</div>}

      <div className="grid grid-2">
        <form className="card stack-sm" onSubmit={handleCreateCategory}>
          <h2>Tạo category</h2>
          <div>
            <label>Tên category</label>
            <input value={categoryForm.name} onChange={(e) => setCategoryForm((p) => ({ ...p, name: e.target.value }))} required />
          </div>
          <div>
            <label>Mô tả</label>
            <textarea
              rows="3"
              value={categoryForm.description}
              onChange={(e) => setCategoryForm((p) => ({ ...p, description: e.target.value }))}
            />
          </div>
          <button className="btn btn-primary" type="submit">
            Tạo category
          </button>
        </form>

        <form className="card stack-sm" onSubmit={handleCreateTag}>
          <h2>Tạo tag</h2>
          <div>
            <label>Tên tag</label>
            <input value={tagForm.name} onChange={(e) => setTagForm({ name: e.target.value })} required />
          </div>
          <button className="btn btn-primary" type="submit">
            Tạo tag
          </button>
        </form>
      </div>

      <div className="grid grid-2">
        <section className="card stack-sm">
          <h2>Danh sách category</h2>
          <div className="list-box">
            {categories.map((item) => (
              <div className="list-row" key={item.id}>
                <div>
                  <strong>{item.name}</strong>
                  <p className="muted-text small-text">{item.description || 'Không có mô tả'}</p>
                </div>
                <span className="tag-chip">#{item.slug}</span>
              </div>
            ))}
          </div>
        </section>

        <section className="card stack-sm">
          <h2>Danh sách tag</h2>
          <div className="list-box">
            {tags.map((item) => (
              <div className="list-row" key={item.id}>
                <strong>{item.name}</strong>
                <span className="tag-chip">#{item.slug}</span>
              </div>
            ))}
          </div>
        </section>
      </div>

      <section className="card stack-sm">
        <h2>Quản lý user / role</h2>
        <div className="table-scroll">
          <table className="table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Username</th>
                <th>Email</th>
                <th>Họ tên</th>
                <th>Role</th>
                <th>Đổi role</th>
              </tr>
            </thead>
            <tbody>
              {users.map((user) => (
                <tr key={user.id}>
                  <td>{user.id}</td>
                  <td>{user.username}</td>
                  <td>{user.email}</td>
                  <td>{user.fullName}</td>
                  <td>{user.role}</td>
                  <td>
                    <div className="row gap-sm wrap">
                      <button className="btn btn-outline" onClick={() => handleChangeRole(user.id, 'USER')}>
                        USER
                      </button>
                      <button className="btn btn-outline" onClick={() => handleChangeRole(user.id, 'ADMIN')}>
                        ADMIN
                      </button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </section>

      <section className="card stack-sm">
        <h2>Publish blog theo ID</h2>
        <p className="muted-text">
          Backend hiện chưa có endpoint list tất cả blog draft cho admin, nên phần này cho phép publish bằng cách nhập blog ID.
        </p>
        <form className="row gap-sm wrap" onSubmit={handlePublishById}>
          <input placeholder="Nhập blog ID" value={publishBlogId} onChange={(e) => setPublishBlogId(e.target.value)} required />
          <button className="btn btn-primary" type="submit">
            Publish blog
          </button>
        </form>
      </section>

      <section className="card stack-sm">
        <div className="row space-between wrap">
          <div>
            <h2>Moderate comment trên blog đã publish</h2>
            <p className="muted-text">Các comment bên dưới lấy từ `GET /blogs` rồi theo link sang bài chi tiết, hoặc ẩn trực tiếp tại đây.</p>
          </div>
        </div>

        {publishedBlogs.content.length === 0 ? (
          <EmptyState title="Không có blog publish" description="Hãy publish thêm dữ liệu từ backend để test phần moderation." />
        ) : (
          <div className="stack-md">
            {publishedBlogs.content.map((blog) => (
              <div className="moderation-card" key={blog.id}>
                <div className="row space-between wrap align-start">
                  <div>
                    <h3>{blog.title}</h3>
                    <p className="muted-text small-text">Blog ID: {blog.id}</p>
                  </div>
                  <Link className="btn btn-outline" to={`/blogs/${blog.slug}`}>
                    Xem chi tiết
                  </Link>
                </div>

                {!blog.comments?.length ? <p className="muted-text">Bài này chưa có comment.</p> : null}
                <div className="stack-sm">
                  {blog.comments?.map((comment) => (
                    <div className="comment-card" key={comment.id}>
                      <div className="row space-between wrap align-start">
                        <div>
                          <strong>{comment.username}</strong>
                          <p>{comment.content}</p>
                        </div>
                        <button className="btn btn-warning" onClick={() => handleHideComment(comment.id)}>
                          Ẩn comment
                        </button>
                      </div>
                    </div>
                  ))}
                </div>
              </div>
            ))}
          </div>
        )}
      </section>
    </div>
  )
}
