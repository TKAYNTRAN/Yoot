export default function Pagination({ page, onChange }) {
  if (!page || page.totalPages <= 1) return null

  return (
    <div className="pagination">
      <button disabled={page.first} className="btn btn-outline" onClick={() => onChange(page.number - 1)}>
        Trang trước
      </button>
      <span>
        Trang {page.number + 1} / {page.totalPages}
      </span>
      <button disabled={page.last} className="btn btn-outline" onClick={() => onChange(page.number + 1)}>
        Trang sau
      </button>
    </div>
  )
}
